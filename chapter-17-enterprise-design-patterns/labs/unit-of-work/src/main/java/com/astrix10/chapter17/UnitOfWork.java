package com.astrix10.chapter17;
import java.util.*;
/** Tracks staged writes and delegates atomic commit/rollback to a transaction boundary. */
public final class UnitOfWork<T> {
 public interface Committer<T>{void commit(List<T> writes);}
 private final List<T> writes=new ArrayList<>(); private final Committer<T> committer; private boolean completed;
 public UnitOfWork(Committer<T> committer){this.committer=Objects.requireNonNull(committer);}
 /** Stages an object for persistence before commit. */
 public void registerNew(T value){ensureOpen();writes.add(Objects.requireNonNull(value));}
 /** Commits all staged writes once. */
 public void commit(){ensureOpen();committer.commit(List.copyOf(writes));completed=true;writes.clear();}
 /** Discards staged writes without publishing them. */
 public void rollback(){ensureOpen();writes.clear();completed=true;}
 private void ensureOpen(){if(completed)throw new IllegalStateException("Unit of work is complete");}
}
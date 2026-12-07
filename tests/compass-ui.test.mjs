import test from 'node:test';
import assert from 'node:assert/strict';
import {shortestRotation,compassReady} from '../compass-ui.mjs';

test('jarum melewati utara melalui lintasan terpendek',()=>{
  assert.equal(shortestRotation(359,1),361);
  assert.equal(shortestRotation(1,359),-1);
  assert.equal(shortestRotation(721,359),719);
});

test('jarum hanya aktif saat sensor cukup akurat dan ponsel datar',()=>{
  assert.equal(compassReady(293,3,false),true);
  assert.equal(compassReady(293,1,false),false);
  assert.equal(compassReady(293,3,true),false);
  assert.equal(compassReady(null,3,false),false);
});

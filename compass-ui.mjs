export const normalizeDegrees=value=>((value%360)+360)%360;
export const shortestRotation=(previous,target)=>{
  const next=normalizeDegrees(target);
  if(!Number.isFinite(previous))return next;
  return previous+((next-normalizeDegrees(previous)+540)%360)-180;
};
export const compassReady=(heading,accuracy,tilted)=>Number.isFinite(heading)&&accuracy>=2&&!tilted;

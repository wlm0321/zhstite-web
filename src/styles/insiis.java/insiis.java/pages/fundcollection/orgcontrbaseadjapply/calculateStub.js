//ODA Generated JavaScript Stub for OrgContrBaseAdjApplyVS.java.calculate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateStub.js"></script>
function calculate(aaz001,grid,begin,end,aab033,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.grid = grid;
  ODA_TRANSMIT_OBJECT.begin = begin;
  ODA_TRANSMIT_OBJECT.end = end;
  ODA_TRANSMIT_OBJECT.aab033 = aab033;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/orgcontrbaseadjapply/CalculateAction.do?method=calculate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


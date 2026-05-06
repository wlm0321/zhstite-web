//ODA Generated JavaScript Stub for BillReferVS.java.xxTest
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="xxTestStub.js"></script>
function xxTest(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/systembillmgmt/billrefer/XxTestAction.do?method=xxTest',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


//ODA Generated JavaScript Stub for BillReferVS.java.problemRefer
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="problemReferStub.js"></script>
function problemRefer(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/systembillmgmt/billrefer/ProblemReferAction.do?method=problemRefer',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


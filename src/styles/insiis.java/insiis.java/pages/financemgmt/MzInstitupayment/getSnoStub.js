//ODA Generated JavaScript Stub for MzInstituPayMentVS.java.getSno
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getSnoStub.js"></script>
function getSno(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/MzInstitupayment/GetSnoAction.do?method=getSno',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


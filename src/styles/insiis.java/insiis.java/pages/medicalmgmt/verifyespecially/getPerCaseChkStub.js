//ODA Generated JavaScript Stub for VerifyEspeciallyVS.java.getPerCaseChk
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPerCaseChkStub.js"></script>
function getPerCaseChk(vedto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.vedto = vedto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/verifyespecially/GetPerCaseChkAction.do?method=getPerCaseChk',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}


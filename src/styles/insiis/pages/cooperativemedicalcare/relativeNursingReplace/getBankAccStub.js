//ODA Generated JavaScript Stub for RelativeNursingReplaceVS.java.getBankAcc
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBankAccStub.js"></script>
function getBankAcc(aae136,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae136 = aae136;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/relativeNursingReplace/GetBankAccAction.do?method=getBankAcc',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


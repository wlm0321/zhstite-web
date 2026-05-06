//ODA Generated JavaScript Stub for BankAccountImportVS.java.checkAccountInfoIsRight
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAccountInfoIsRightStub.js"></script>
function checkAccountInfoIsRight(info,param1,eac158,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.info = info;
  ODA_TRANSMIT_OBJECT.param1 = param1;
  ODA_TRANSMIT_OBJECT.eac158 = eac158;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/bankaccountimport/CheckAccountInfoIsRightAction.do?method=checkAccountInfoIsRight',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


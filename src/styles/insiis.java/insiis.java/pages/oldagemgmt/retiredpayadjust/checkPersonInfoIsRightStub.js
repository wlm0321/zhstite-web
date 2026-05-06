//ODA Generated JavaScript Stub for RetiredPayAdjustVS.java.checkPersonInfoIsRight
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonInfoIsRightStub.js"></script>
function checkPersonInfoIsRight(aaz001,aae041,info,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.info = info;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae041 = aae041;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/retiredpayadjust/CheckPersonInfoIsRightAction.do?method=checkPersonInfoIsRight',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


//ODA Generated JavaScript Stub for EnterbenefitpatchVS.java.checkAccountInfoIsRight
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAccountInfoIsRightStub.js"></script>
function checkAccountInfoIsRight(queryData,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.queryData = queryData;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterbenefitpatch/CheckAccountInfoIsRightAction.do?method=checkAccountInfoIsRight',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


//ODA Generated JavaScript Stub for AccountldVS.java.checkAccountInfoIsRight
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAccountInfoIsRightStub.js"></script>
function checkAccountInfoIsRight(listData,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.listData = listData;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/accountld/CheckAccountInfoIsRightAction.do?method=checkAccountInfoIsRight',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


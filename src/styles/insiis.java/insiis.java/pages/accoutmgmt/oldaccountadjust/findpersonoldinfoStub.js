//ODA Generated JavaScript Stub for OldAccountAdjustVS.java.findpersonoldinfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findpersonoldinfoStub.js"></script>
function findpersonoldinfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldaccountadjust/FindpersonoldinfoAction.do?method=findpersonoldinfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


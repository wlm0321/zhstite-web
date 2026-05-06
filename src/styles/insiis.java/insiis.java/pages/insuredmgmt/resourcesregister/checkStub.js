//ODA Generated JavaScript Stub for RegisterVS.java.check
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkStub.js"></script>
function check(aaz308,aae016,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  ODA_TRANSMIT_OBJECT.aae016 = aae016;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/resourcesregister/CheckAction.do?method=check',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


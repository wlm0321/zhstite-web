//ODA Generated JavaScript Stub for PersonconinfoVS.java.getAae007dy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAae007dyStub.js"></script>
function getAae007dy(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/personconinfo/GetAae007dyAction.do?method=getAae007dy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


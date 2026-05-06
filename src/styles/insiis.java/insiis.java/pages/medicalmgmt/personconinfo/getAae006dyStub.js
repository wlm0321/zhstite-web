//ODA Generated JavaScript Stub for PersonconinfoVS.java.getAae006dy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAae006dyStub.js"></script>
function getAae006dy(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/personconinfo/GetAae006dyAction.do?method=getAae006dy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


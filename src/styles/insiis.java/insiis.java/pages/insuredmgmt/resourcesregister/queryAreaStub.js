//ODA Generated JavaScript Stub for RegisterVS.java.queryArea
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryAreaStub.js"></script>
function queryArea(type,aaa102,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.type = type;
  ODA_TRANSMIT_OBJECT.aaa102 = aaa102;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/resourcesregister/QueryAreaAction.do?method=queryArea',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


//ODA Generated JavaScript Stub for ylydzrShVS.java.getgrid
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getgridStub.js"></script>
function getgrid(aaz308,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/xianshangylzy/ybzr/GetgridAction.do?method=getgrid',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


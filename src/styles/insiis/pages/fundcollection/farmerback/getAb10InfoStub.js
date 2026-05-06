//ODA Generated JavaScript Stub for FarmerBackVS.java.getAb10Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAb10InfoStub.js"></script>
function getAb10Info(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/farmerback/GetAb10InfoAction.do?method=getAb10Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


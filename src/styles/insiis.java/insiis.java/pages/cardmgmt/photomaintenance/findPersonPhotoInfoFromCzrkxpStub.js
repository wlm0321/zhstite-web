//ODA Generated JavaScript Stub for PhotoMaintenanceVS.java.findPersonPhotoInfoFromCzrkxp
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findPersonPhotoInfoFromCzrkxpStub.js"></script>
function findPersonPhotoInfoFromCzrkxp(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/photomaintenance/FindPersonPhotoInfoFromCzrkxpAction.do?method=findPersonPhotoInfoFromCzrkxp',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


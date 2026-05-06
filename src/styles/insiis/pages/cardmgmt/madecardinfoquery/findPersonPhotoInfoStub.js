//ODA Generated JavaScript Stub for MadeCardInfoQueryVS.java.findPersonPhotoInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findPersonPhotoInfoStub.js"></script>
function findPersonPhotoInfo(aac001,index,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.index = index;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/madecardinfoquery/FindPersonPhotoInfoAction.do?method=findPersonPhotoInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


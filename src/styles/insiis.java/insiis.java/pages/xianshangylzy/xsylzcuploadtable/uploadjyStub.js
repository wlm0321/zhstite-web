//ODA Generated JavaScript Stub for UploadTableVS.java.uploadjy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="uploadjyStub.js"></script>
function uploadjy(aaz308,jy,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  ODA_TRANSMIT_OBJECT.jy = jy;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/uploadtable/UploadjyAction.do?method=uploadjy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


//ODA Generated JavaScript Stub for DownloadCollectionVS.java.saveDy0010ByAac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveDy0010ByAac001Stub.js"></script>
function saveDy0010ByAac001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/bzddownload/SaveDy0010ByAac001Action.do?method=saveDy0010ByAac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


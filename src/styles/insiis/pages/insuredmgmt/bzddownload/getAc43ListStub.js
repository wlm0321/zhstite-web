//ODA Generated JavaScript Stub for DownloadCollectionVS.java.getAc43List
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAc43ListStub.js"></script>
function getAc43List(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/bzddownload/GetAc43ListAction.do?method=getAc43List',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


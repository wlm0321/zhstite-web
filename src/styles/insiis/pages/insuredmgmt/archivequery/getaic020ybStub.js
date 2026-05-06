//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getaic020yb
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getaic020ybStub.js"></script>
function getaic020yb(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/Getaic020ybAction.do?method=getaic020yb',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


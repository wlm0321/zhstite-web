//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getAic004
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAic004Stub.js"></script>
function getAic004(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetAic004Action.do?method=getAic004',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


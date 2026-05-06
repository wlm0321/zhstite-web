//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getAic005
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAic005Stub.js"></script>
function getAic005(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetAic005Action.do?method=getAic005',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


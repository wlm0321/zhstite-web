//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getPersonInsureChangeInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonInsureChangeInfoStub.js"></script>
function getPersonInsureChangeInfo(aaz002,changeFlag,archiveFlag,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz002 = aaz002;
  ODA_TRANSMIT_OBJECT.changeFlag = changeFlag;
  ODA_TRANSMIT_OBJECT.archiveFlag = archiveFlag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetPersonInsureChangeInfoAction.do?method=getPersonInsureChangeInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}


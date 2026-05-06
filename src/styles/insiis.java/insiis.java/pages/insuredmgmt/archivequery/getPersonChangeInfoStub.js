//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getPersonChangeInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonChangeInfoStub.js"></script>
function getPersonChangeInfo(aaz002,changeFlag,archiveFlag,propertyFlag,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz002 = aaz002;
  ODA_TRANSMIT_OBJECT.changeFlag = changeFlag;
  ODA_TRANSMIT_OBJECT.archiveFlag = archiveFlag;
  ODA_TRANSMIT_OBJECT.propertyFlag = propertyFlag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetPersonChangeInfoAction.do?method=getPersonChangeInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}


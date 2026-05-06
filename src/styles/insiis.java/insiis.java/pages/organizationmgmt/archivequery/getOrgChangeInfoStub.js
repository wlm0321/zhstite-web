//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getOrgChangeInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgChangeInfoStub.js"></script>
function getOrgChangeInfo(aaz002,changeFlag,archiveFlag,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz002 = aaz002;
  ODA_TRANSMIT_OBJECT.changeFlag = changeFlag;
  ODA_TRANSMIT_OBJECT.archiveFlag = archiveFlag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetOrgChangeInfoAction.do?method=getOrgChangeInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}


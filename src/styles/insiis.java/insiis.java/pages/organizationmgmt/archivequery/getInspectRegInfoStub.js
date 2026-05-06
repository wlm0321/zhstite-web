//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getInspectRegInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInspectRegInfoStub.js"></script>
function getInspectRegInfo(aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetInspectRegInfoAction.do?method=getInspectRegInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}


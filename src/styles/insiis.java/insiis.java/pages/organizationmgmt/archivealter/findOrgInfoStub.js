//ODA Generated JavaScript Stub for ArchiveAlterVS.java.findOrgInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findOrgInfoStub.js"></script>
function findOrgInfo(aab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivealter/FindOrgInfoAction.do?method=findOrgInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


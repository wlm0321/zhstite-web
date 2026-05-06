//ODA Generated JavaScript Stub for ArchivesAlterEnterpriseVS.java.searchaae010
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="searchaae010Stub.js"></script>
function searchaae010(aae010,aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae010 = aae010;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/ArchivesAlterEnterprise/Searchaae010Action.do?method=searchaae010',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


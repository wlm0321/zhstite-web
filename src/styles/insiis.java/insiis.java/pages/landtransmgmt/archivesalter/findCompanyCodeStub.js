//ODA Generated JavaScript Stub for ArchivesAlterVS.java.findCompanyCode
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findCompanyCodeStub.js"></script>
function findCompanyCode(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landtransmgmt/archivesalter/FindCompanyCodeAction.do?method=findCompanyCode',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


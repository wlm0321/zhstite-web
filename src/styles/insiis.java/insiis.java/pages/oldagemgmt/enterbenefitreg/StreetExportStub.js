//ODA Generated JavaScript Stub for EnterbenefitregVS.java.StreetExport
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="StreetExportStub.js"></script>
function StreetExport(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterbenefitreg/StreetExportAction.do?method=StreetExport',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


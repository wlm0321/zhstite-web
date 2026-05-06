//ODA Generated JavaScript Stub for Enterbenefitreg1VS.java.StreetExport1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="StreetExport1Stub.js"></script>
function StreetExport1(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterbenefitreg1/StreetExport1Action.do?method=StreetExport1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


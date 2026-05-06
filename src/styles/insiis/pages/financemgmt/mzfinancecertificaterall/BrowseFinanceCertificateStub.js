//ODA Generated JavaScript Stub for MzFinanceCertificateAllVS.java.BrowseFinanceCertificate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="BrowseFinanceCertificateStub.js"></script>
function BrowseFinanceCertificate(ead028,ead005,aaa121,ead040,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead028 = ead028;
  ODA_TRANSMIT_OBJECT.ead005 = ead005;
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  ODA_TRANSMIT_OBJECT.ead040 = ead040;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/mzfinancecertificaterall/BrowseFinanceCertificateAction.do?method=BrowseFinanceCertificate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


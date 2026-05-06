//ODA Generated JavaScript Stub for JBFinanceCertificateAllVS.java.getTotal
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getTotalStub.js"></script>
function getTotal(ead005,aaa121_s,ead040,ead130,begin_time,end_time,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead005 = ead005;
  ODA_TRANSMIT_OBJECT.aaa121_s = aaa121_s;
  ODA_TRANSMIT_OBJECT.ead040 = ead040;
  ODA_TRANSMIT_OBJECT.ead130 = ead130;
  ODA_TRANSMIT_OBJECT.begin_time = begin_time;
  ODA_TRANSMIT_OBJECT.end_time = end_time;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/jbfinancecertificateall/GetTotalAction.do?method=getTotal',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


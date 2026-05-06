//ODA Generated JavaScript Stub for JBFinanceCertificateAllVS.java.getAd13
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAd13Stub.js"></script>
function getAd13(ead005,aaa121_s,ead040,ead130,begin_time,end_time,start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead005 = ead005;
  ODA_TRANSMIT_OBJECT.aaa121_s = aaa121_s;
  ODA_TRANSMIT_OBJECT.ead040 = ead040;
  ODA_TRANSMIT_OBJECT.ead130 = ead130;
  ODA_TRANSMIT_OBJECT.begin_time = begin_time;
  ODA_TRANSMIT_OBJECT.end_time = end_time; 
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/jbfinancecertificateall/GetAd13Action.do?method=getAd13',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


//ODA Generated JavaScript Stub for InstituPayMentChxVS.java.snedfinance
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="snedfinanceStub.js"></script>
function snedfinance(aaz107,aaa121,aae117,begin_date,end_date,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz107 = aaz107;
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  ODA_TRANSMIT_OBJECT.aae117 = aae117;
  ODA_TRANSMIT_OBJECT.begin_date = begin_date;
  ODA_TRANSMIT_OBJECT.end_date = end_date;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/Institupaymentchx/SnedfinanceAction.do?method=snedfinance',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


//ODA Generated JavaScript Stub for BillQueryVS.java.billQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="billQueryStub.js"></script>
function billQuery(start,limit,billstyle,xtbeg,xtend,billflag,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  ODA_TRANSMIT_OBJECT.billstyle = billstyle;
  ODA_TRANSMIT_OBJECT.xtbeg = xtbeg;
  ODA_TRANSMIT_OBJECT.xtend = xtend;
  ODA_TRANSMIT_OBJECT.billflag = billflag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/systembillmgmt/billquery/BillQueryAction.do?method=billQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


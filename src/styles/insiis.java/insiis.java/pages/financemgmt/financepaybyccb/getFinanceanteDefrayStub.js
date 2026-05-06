//ODA Generated JavaScript Stub for FinancePayByCCBVS.java.getFinanceanteDefray
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFinanceanteDefrayStub.js"></script>
function getFinanceanteDefray(aac001,aaz001,aaa121,aae117,begin_date,end_date,ccbflag,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  ODA_TRANSMIT_OBJECT.aae117 = aae117;
  ODA_TRANSMIT_OBJECT.begin_date = begin_date;
  ODA_TRANSMIT_OBJECT.end_date = end_date;
  ODA_TRANSMIT_OBJECT.ccbflag = ccbflag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/financepaybyccb/GetFinanceanteDefrayAction.do?method=getFinanceanteDefray',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


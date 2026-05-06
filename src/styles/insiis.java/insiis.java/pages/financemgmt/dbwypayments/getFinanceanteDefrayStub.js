//ODA Generated JavaScript Stub for DbwyPaymentsVS.java.getFinanceanteDefray
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFinanceanteDefrayStub.js"></script>
function getFinanceanteDefray(aae117,begin_date,end_date,parm,aab301,aaa121_s,aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae117 = aae117;
  ODA_TRANSMIT_OBJECT.begin_date = begin_date;
  ODA_TRANSMIT_OBJECT.end_date = end_date;
  ODA_TRANSMIT_OBJECT.parm = parm;
  ODA_TRANSMIT_OBJECT.aab301 = aab301;
  ODA_TRANSMIT_OBJECT.aaa121_s = aaa121_s;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/dbwypayments/GetFinanceanteDefrayAction.do?method=getFinanceanteDefray',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


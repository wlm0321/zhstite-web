//ODA Generated JavaScript Stub for CivilMedReimbursedVS.java.calc
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcStub.js"></script>
function calc(sql,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.sql = sql;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/civilmedreimbursed/CalcAction.do?method=calc',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


//ODA Generated JavaScript Stub for AvgSalaryAlterVS.java.loadAvgSalary
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadAvgSalaryStub.js"></script>
function loadAvgSalary(aaz001,eaa021,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.eaa021 = eaa021;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/avgsalaryalter/LoadAvgSalaryAction.do?method=loadAvgSalary',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


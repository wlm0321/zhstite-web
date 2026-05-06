//ODA Generated JavaScript Stub for FinanceSubjectVS.java.load
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadStub.js"></script>
function load(ead003,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead003 = ead003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/financesubject/LoadAction.do?method=load',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}


//ODA Generated JavaScript Stub for OldAgInsToEmpPensionVS.java.calculateData
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateDataStub.js"></script>
function calculateData(aac001,eac046,eaa022,flag_zdbj,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac046 = eac046;
  ODA_TRANSMIT_OBJECT.eaa022 = eaa022;
  ODA_TRANSMIT_OBJECT.flag_zdbj = flag_zdbj;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmgmt/oldaginstoemppension/CalculateDataAction.do?method=calculateData',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


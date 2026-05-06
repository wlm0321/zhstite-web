//ODA Generated JavaScript Stub for OldageTransoutApplyVS.java.OldAccountCalculate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="OldAccountCalculateStub.js"></script>
function OldAccountCalculate(aac001,eac040,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac040 = eac040;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransoutapply/OldAccountCalculateAction.do?method=OldAccountCalculate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


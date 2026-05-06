//ODA Generated JavaScript Stub for HospitalizeVerifyVS.java.deductFundSave
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="deductFundSaveStub.js"></script>
function deductFundSave(mdldto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.mdldto = mdldto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/hospitalizeverify/DeductFundSaveAction.do?method=deductFundSave',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


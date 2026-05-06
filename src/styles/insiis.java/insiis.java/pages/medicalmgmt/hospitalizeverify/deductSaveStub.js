//ODA Generated JavaScript Stub for HospitalizeVerifyVS.java.deductSave
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="deductSaveStub.js"></script>
function deductSave(mdldto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.mdldto = mdldto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/hospitalizeverify/DeductSaveAction.do?method=deductSave',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


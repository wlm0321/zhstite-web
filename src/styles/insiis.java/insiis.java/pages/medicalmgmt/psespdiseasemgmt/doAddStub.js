//ODA Generated JavaScript Stub for PsEspDiseaseMgmtVS.java.doAdd
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="doAddStub.js"></script>
function doAdd(edcDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.edcDTO = edcDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/psespdiseasemgmt/DoAddAction.do?method=doAdd',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}


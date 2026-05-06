//ODA Generated JavaScript Stub for BatchCivilAdminRegVS.java.saveExcelToKl61
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveExcelToKl61Stub.js"></script>
function saveExcelToKl61(grid,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.grid = grid;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civiladmin/batchciviladminreg/SaveExcelToKl61Action.do?method=saveExcelToKl61',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


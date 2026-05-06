//ODA Generated JavaScript Stub for MedtijiancalVS.java.queryByYear
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryByYearStub.js"></script>
function queryByYear(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medtijiancal/QueryByYearAction.do?method=queryByYear',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}


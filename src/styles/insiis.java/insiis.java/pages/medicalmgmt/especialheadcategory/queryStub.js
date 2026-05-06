//ODA Generated JavaScript Stub for EspecialHeadCategoryVS.java.query
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryStub.js"></script>
function query(ehDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ehDTO = ehDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especialheadcategory/QueryAction.do?method=query',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}


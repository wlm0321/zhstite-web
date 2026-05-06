//ODA Generated JavaScript Stub for InsurMappingFoundVS.java.load
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadStub.js"></script>
function load(aaz072,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz072 = aaz072;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/insurmappingfound/LoadAction.do?method=load',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}


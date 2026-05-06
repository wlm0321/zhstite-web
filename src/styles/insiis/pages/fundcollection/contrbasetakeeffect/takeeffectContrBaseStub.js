//ODA Generated JavaScript Stub for ContrBaseTakeEffectVS.java.takeeffectContrBase
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="takeeffectContrBaseStub.js"></script>
function takeeffectContrBase(year, grid,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.grid = grid;
  ODA_TRANSMIT_OBJECT.year = year;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/contrbasetakeeffect/TakeeffectContrBaseAction.do?method=takeeffectContrBase',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}


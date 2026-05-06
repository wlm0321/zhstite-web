//ODA Generated JavaScript Stub for CivilThreeNoOrHolderVS.java.checkInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkInsureInfoStub.js"></script>
function checkInsureInfo(hkm1Data,aae030,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.hkm1Data = hkm1Data;
  ODA_TRANSMIT_OBJECT.aae030 = aae030;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilmedical/civilthreenoorholder/CheckInsureInfoAction.do?method=checkInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

